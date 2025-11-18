package org.example;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import org.example.bdrd.*;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public class Main {
    public static void main(String[] args) throws IOException {

        // --- TAHAP PARSING ---
        String resourceName = "Checkout.feature";
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        InputStream inputStream = classLoader.getResourceAsStream(resourceName);

        if (inputStream == null) {
            System.err.println("Error: Tidak dapat menemukan file '" + resourceName + "'");
            return;
        }

        CharStream input = CharStreams.fromStream(inputStream);
        BDRLLexer lexer = new BDRLLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        BDRLParser parser = new BDRLParser(tokens);
        ParseTree tree = parser.program();

        // System.out.println("Parse Tree:\n" + tree.toStringTree(parser));

        // --- TAHAP GENERASI ---

        // 8. Buat instance Visitor Anda
        TestGeneratorVisitor visitor = new TestGeneratorVisitor();

        // 9. Jalankan Visitor pada 'tree'
        visitor.visit(tree);

        // 10. Dapatkan kode Java yang sudah jadi dari visitor
        String generatedJavaCode = visitor.getGeneratedJavaCode();

        // 11. Dapatkan nama file yang disarankan
        String outputFileName = visitor.getJavaClassName() + ".java";

        // 12. Tulis string ke file di root folder proyek
        try (PrintWriter writer = new PrintWriter(outputFileName, "UTF-8")) {
            writer.println(generatedJavaCode);
            System.out.println("\n========================================");
            System.out.println("✅ BERHASIL!");
            System.out.println("File " + outputFileName + " telah di-generate.");
            System.out.println("========================================");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}