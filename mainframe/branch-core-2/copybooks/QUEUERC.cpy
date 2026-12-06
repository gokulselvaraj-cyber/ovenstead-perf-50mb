      * QUEUERC - QUEUE RECORD
       01  QUEUE-RECORD.
           05  QUEUE-ID              PIC X(12).
           05  QUEUE-REGION                PIC X(10).
           05  QUEUE-BRANCH-CODE           PIC X(20).
           05  QUEUE-REFERENCE             PIC X(20).
           05  QUEUE-EXPIRY-DATE           PIC X(08).
           05  QUEUE-REASON-CODE           PIC X(20).
           05  QUEUE-APPROVED-BY           PIC X(20).
           05  QUEUE-CUSTOMER-ID           PIC X(20).
           05  QUEUE-RISK-BAND             PIC X(10).
           05  QUEUE-ATTEMPTS              PIC 9(05).
           05  QUEUE-RATE-PERCENT          PIC 9(02)V9(03).
           05  QUEUE-FEE-AMOUNT            PIC S9(11)V99 COMP-3.
           05  QUEUE-PRIORITY              PIC 9(05).
           05  QUEUE-EFFECTIVE-DATE        PIC X(08).
           05  QUEUE-ACTIVE                PIC X(01).
           05  QUEUE-LIMIT-AMOUNT          PIC S9(11)V99 COMP-3.
           05  QUEUE-AMOUNT                PIC S9(11)V99 COMP-3.
           05  QUEUE-ACCOUNT-ID            PIC X(20).
           05  QUEUE-CREATED-AT            PIC X(26).
           05  QUEUE-EXTERNAL-ID           PIC X(20).
           05  QUEUE-TERM                  PIC 9(05).
           05  QUEUE-CHANNEL               PIC X(10).
           05  QUEUE-SCORE                 PIC 9(05).
           05  QUEUE-NOTE                  PIC X(20).
           05  QUEUE-DUE-DATE              PIC X(08).
           05  QUEUE-CURRENCY              PIC X(20).
           05  QUEUE-UPDATED-AT            PIC X(26).
           05  QUEUE-PRODUCT-CODE          PIC X(20).
           05  QUEUE-STATUS                PIC X(10).
