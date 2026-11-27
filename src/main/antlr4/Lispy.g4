grammar Lispy;

lexpr : eform EOF;

eform : '(' '*' eform eform+ ')'
      | '(' '/' eform eform+ ')'
      | '(' '+' eform eform+ ')'
      | '(' '-' eform eform+ ')'
      | '(' '-' eform ')'
      | INT
      ;

INT   : [0-9]+ ;

WS    : [\t\n\r] -> skip;