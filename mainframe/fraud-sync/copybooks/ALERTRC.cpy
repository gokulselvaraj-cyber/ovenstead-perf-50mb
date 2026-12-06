      * ALERTRC - ALERT RECORD
       01  ALERT-RECORD.
           05  ALERT-ID              PIC X(12).
           05  ALERT-REGION                PIC X(10).
           05  ALERT-FEE-AMOUNT            PIC S9(11)V99 COMP-3.
           05  ALERT-EFFECTIVE-DATE        PIC X(08).
           05  ALERT-CURRENCY              PIC X(20).
           05  ALERT-PRODUCT-CODE          PIC X(20).
           05  ALERT-CHANNEL               PIC X(10).
           05  ALERT-CUSTOMER-ID           PIC X(20).
           05  ALERT-ATTEMPTS              PIC 9(05).
           05  ALERT-PRIORITY              PIC 9(05).
           05  ALERT-TERM                  PIC 9(05).
           05  ALERT-DUE-DATE              PIC X(08).
           05  ALERT-ACCOUNT-ID            PIC X(20).
           05  ALERT-SCORE                 PIC 9(05).
           05  ALERT-STATUS                PIC X(10).
           05  ALERT-UPDATED-AT            PIC X(26).
           05  ALERT-AMOUNT                PIC S9(11)V99 COMP-3.
           05  ALERT-RISK-BAND             PIC X(10).
           05  ALERT-ACTIVE                PIC X(01).
           05  ALERT-APPROVED-BY           PIC X(20).
           05  ALERT-EXPIRY-DATE           PIC X(08).
           05  ALERT-CREATED-AT            PIC X(26).
           05  ALERT-BRANCH-CODE           PIC X(20).
           05  ALERT-LIMIT-AMOUNT          PIC S9(11)V99 COMP-3.
           05  ALERT-NOTE                  PIC X(20).
           05  ALERT-REASON-CODE           PIC X(20).
           05  ALERT-RATE-PERCENT          PIC 9(02)V9(03).
           05  ALERT-EXTERNAL-ID           PIC X(20).
           05  ALERT-REFERENCE             PIC X(20).
