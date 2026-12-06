      * RULERC - RULE RECORD
       01  RULE-RECORD.
           05  RULE-ID              PIC X(12).
           05  RULE-STATUS                 PIC X(10).
           05  RULE-EXPIRY-DATE            PIC X(08).
           05  RULE-AMOUNT                 PIC S9(11)V99 COMP-3.
           05  RULE-SCORE                  PIC 9(05).
           05  RULE-ACCOUNT-ID             PIC X(20).
           05  RULE-REASON-CODE            PIC X(20).
           05  RULE-LIMIT-AMOUNT           PIC S9(11)V99 COMP-3.
           05  RULE-ATTEMPTS               PIC 9(05).
           05  RULE-PRIORITY               PIC 9(05).
           05  RULE-CURRENCY               PIC X(20).
           05  RULE-NOTE                   PIC X(20).
           05  RULE-EXTERNAL-ID            PIC X(20).
           05  RULE-EFFECTIVE-DATE         PIC X(08).
           05  RULE-UPDATED-AT             PIC X(26).
           05  RULE-REGION                 PIC X(10).
           05  RULE-REFERENCE              PIC X(20).
           05  RULE-RISK-BAND              PIC X(10).
           05  RULE-CHANNEL                PIC X(10).
           05  RULE-BRANCH-CODE            PIC X(20).
           05  RULE-RATE-PERCENT           PIC 9(02)V9(03).
           05  RULE-APPROVED-BY            PIC X(20).
           05  RULE-DUE-DATE               PIC X(08).
           05  RULE-ACTIVE                 PIC X(01).
           05  RULE-PRODUCT-CODE           PIC X(20).
           05  RULE-CUSTOMER-ID            PIC X(20).
           05  RULE-CREATED-AT             PIC X(26).
           05  RULE-FEE-AMOUNT             PIC S9(11)V99 COMP-3.
           05  RULE-TERM                   PIC 9(05).
