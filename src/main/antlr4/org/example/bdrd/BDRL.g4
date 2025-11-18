grammar BDRL;

//
// --- PARSER RULES ---
//
program
    : feature+ EOF
    ;

feature
    : FEATURE COLON textLine description? scenario+
    ;

scenario
    : SCENARIO COLON textLine step+
    ;

step
    : (GIVEN | WHEN | THEN) textLine
    ;

description
    : textLine
    ;

textLine
    : TEXT+
    ;

//
// --- LEXER RULES ---
//

// Keywords (Paling spesifik)
FEATURE   : 'Feature';
SCENARIO  : 'Scenario';
GIVEN     : 'Given';
WHEN      : 'When';
THEN      : 'Then';

// Literals (Spesifik)
COLON     : ':';

// Aturan yang Diabaikan (skip)
COMMENT   : '#' ~[\r\n]* -> skip ;
WS        : [ \t\r\n]+ -> skip ; // Abaikan spasi DAN newline

// Aturan Umum (Paling "rakus", harus TERAKHIR)
// Ini menangkap kata-kata, angka, dan string dalam tanda kutip
TEXT
    : ( '"' ~["]* '"' )         // "string dalam kutip"
    | ( [a-zA-Z_0-9]+ )         // kata_biasa atau angka
    ;