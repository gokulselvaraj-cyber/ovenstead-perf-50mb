      * RISKSCRC - RISKSCORE RECORD
       01  RISKSC-RECORD.
           05  RISKSC-ID              PIC X(12).
           05  RISKSC-UPDATED-AT           PIC X(26).
           05  RISKSC-CREATED-AT           PIC X(26).
           05  RISKSC-REGION               PIC X(10).
           05  RISKSC-BRANCH-CODE          PIC X(20).
           05  RISKSC-STATUS               PIC X(10).
           05  RISKSC-PRIORITY             PIC 9(05).
           05  RISKSC-RATE-PERCENT         PIC 9(02)V9(03).
           05  RISKSC-PRODUCT-CODE         PIC X(20).
           05  RISKSC-TERM                 PIC 9(05).
           05  RISKSC-ACCOUNT-ID           PIC X(20).
           05  RISKSC-NOTE                 PIC X(20).
           05  RISKSC-CUSTOMER-ID          PIC X(20).
           05  RISKSC-CHANNEL              PIC X(10).
           05  RISKSC-ACTIVE               PIC X(01).
           05  RISKSC-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  RISKSC-RISK-BAND            PIC X(10).
           05  RISKSC-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  RISKSC-ATTEMPTS             PIC 9(05).
           05  RISKSC-AMOUNT               PIC S9(11)V99 COMP-3.
           05  RISKSC-DUE-DATE             PIC X(08).
           05  RISKSC-SCORE                PIC 9(05).
           05  RISKSC-CURRENCY             PIC X(20).
           05  RISKSC-REASON-CODE          PIC X(20).
           05  RISKSC-REFERENCE            PIC X(20).
           05  RISKSC-EFFECTIVE-DATE       PIC X(08).
           05  RISKSC-EXTERNAL-ID          PIC X(20).
           05  RISKSC-EXPIRY-DATE          PIC X(08).
           05  RISKSC-APPROVED-BY          PIC X(20).
