package org.example;

// Impor parser ANTLR Anda
import org.example.bdrd.*;
// Impor ini untuk mendapatkan teks dari token
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.stream.Collectors;

/**
 * Ini adalah kelas inti dari proyek Anda.
 * Kelas ini 'mengunjungi' setiap node di Parse Tree dan membangun
 * string file Java sebagai hasilnya.
 */
public class TestGeneratorVisitor extends BDRLBaseVisitor<Void> {

    // StringBuilder untuk menampung seluruh file .java
    private final StringBuilder javaFileContent = new StringBuilder();
    private String javaClassName = "";

    /**
     * Metode helper untuk mengambil kode Java yang telah digenerate.
     */
    public String getGeneratedJavaCode() {
        return javaFileContent.toString();
    }

    /**
     * Metode helper untuk mendapatkan nama kelas yang disarankan.
     */
    public String getJavaClassName() {
        return this.javaClassName;
    }

    // --- METODE VISITOR (di-override dari BDRLBaseVisitor) ---

    /**
     * Dipanggil saat pertama kali mengunjungi 'feature'.
     */
    @Override
    public Void visitFeature(BDRLParser.FeatureContext ctx) {
        // 1. Ambil nama Fitur dari node 'textLine'
        String featureName = getTextFromTextLine(ctx.textLine());

        // 2. Ubah menjadi nama Class (misal: AutentikasiPenggunaTest)
        this.javaClassName = featureName.replaceAll("\\s+", "") + "Test";

        // 3. Mulai tulis kerangka class Java
        javaFileContent.append("import org.junit.Test;\n");
        javaFileContent.append("import static org.junit.Assert.*;\n\n");
        javaFileContent.append("// Dihasilkan secara otomatis oleh BDRL-Generator\n");
        javaFileContent.append("public class ").append(this.javaClassName).append(" {\n\n");

        // 4. Kunjungi semua anak-nya (yaitu 'scenario')
        visitChildren(ctx);

        // 5. Tutup kurung kurawal class
        javaFileContent.append("}\n");

        return null; // Kita pakai Void, jadi kembalikan null
    }

    /**
     * Dipanggil saat mengunjungi 'scenario'.
     */
    @Override
    public Void visitScenario(BDRLParser.ScenarioContext ctx) {
        // 1. Ambil nama Skenario
        String scenarioName = getTextFromTextLine(ctx.textLine());

        // 2. Ubah menjadi nama fungsi (misal: testLoginBerhasil)
        String methodName = "test" + scenarioName.replaceAll("\\s+", "");

        // 3. Tulis kerangka method
        javaFileContent.append("    @Test\n");
        javaFileContent.append("    public void ").append(methodName).append("() {\n");
        javaFileContent.append("        // Skenario: ").append(scenarioName).append("\n");

        // 4. Kunjungi semua anak-nya (yaitu 'step')
        // Ini akan menambahkan komentar Given/When/Then
        visitChildren(ctx);

        // 5. Tambahkan stub 'fail' sesuai aturan di laporan
        javaFileContent.append("\n");
        javaFileContent.append("        // TODO: Implementasikan logika tes di sini\n");
        javaFileContent.append("        fail(\"Test '" + scenarioName + "' belum diimplementasi.\");\n");
        javaFileContent.append("    }\n\n");

        return null;
    }

    /**
     * Dipanggil saat mengunjungi 'step'.
     */
    @Override
    public Void visitStep(BDRLParser.StepContext ctx) {
        // 1. Ambil tipe step (Given/When/Then)
        String stepType = ctx.getChild(0).getText(); // Ambil 'Given', 'When', atau 'Then'

        // 2. Ambil teks lengkap dari 'textLine'
        String stepText = getTextFromTextLine(ctx.textLine());

        // 3. Tambahkan sebagai komentar di dalam method
        javaFileContent.append("        // ").append(stepType).append(" ").append(stepText).append("\n");

        return null;
    }

    /**
     * Metode 'helper' pribadi untuk mengekstrak teks lengkap dari
     * aturan 'textLine' (yang terdiri dari banyak token TEXT).
     */
    private String getTextFromTextLine(BDRLParser.TextLineContext textLineCtx) {
        if (textLineCtx == null) {
            return "";
        }

        // Menggabungkan semua token TEXT menjadi satu string, dipisahkan spasi
        return textLineCtx.TEXT().stream()
                .map(TerminalNode::getText)
                .collect(Collectors.joining(" "));
    }
}