      * SCHEDURC - SCHEDULE RECORD
       01  SCHEDU-RECORD.
           05  SCHEDU-ID              PIC X(12).
           05  SCHEDU-REASON-CODE          PIC X(20).
           05  SCHEDU-BRANCH-CODE          PIC X(20).
           05  SCHEDU-EXTERNAL-ID          PIC X(20).
           05  SCHEDU-REGION               PIC X(10).
           05  SCHEDU-PRIORITY             PIC 9(05).
           05  SCHEDU-UPDATED-AT           PIC X(26).
           05  SCHEDU-NOTE                 PIC X(20).
           05  SCHEDU-REFERENCE            PIC X(20).
           05  SCHEDU-APPROVED-BY          PIC X(20).
           05  SCHEDU-RISK-BAND            PIC X(10).
           05  SCHEDU-SCORE                PIC 9(05).
           05  SCHEDU-TERM                 PIC 9(05).
           05  SCHEDU-ACTIVE               PIC X(01).
           05  SCHEDU-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  SCHEDU-CURRENCY             PIC X(20).
           05  SCHEDU-ATTEMPTS             PIC 9(05).
           05  SCHEDU-STATUS               PIC X(10).
           05  SCHEDU-DUE-DATE             PIC X(08).
           05  SCHEDU-RATE-PERCENT         PIC 9(02)V9(03).
           05  SCHEDU-AMOUNT               PIC S9(11)V99 COMP-3.
           05  SCHEDU-EXPIRY-DATE          PIC X(08).
           05  SCHEDU-ACCOUNT-ID           PIC X(20).
           05  SCHEDU-PRODUCT-CODE         PIC X(20).
           05  SCHEDU-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  SCHEDU-CREATED-AT           PIC X(26).
           05  SCHEDU-EFFECTIVE-DATE       PIC X(08).
           05  SCHEDU-CUSTOMER-ID          PIC X(20).
           05  SCHEDU-CHANNEL              PIC X(10).
