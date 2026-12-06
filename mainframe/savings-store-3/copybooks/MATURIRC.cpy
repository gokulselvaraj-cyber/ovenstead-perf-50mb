      * MATURIRC - MATURITY RECORD
       01  MATURI-RECORD.
           05  MATURI-ID              PIC X(12).
           05  MATURI-PRIORITY             PIC 9(05).
           05  MATURI-ACTIVE               PIC X(01).
           05  MATURI-REFERENCE            PIC X(20).
           05  MATURI-BRANCH-CODE          PIC X(20).
           05  MATURI-CHANNEL              PIC X(10).
           05  MATURI-CURRENCY             PIC X(20).
           05  MATURI-AMOUNT               PIC S9(11)V99 COMP-3.
           05  MATURI-RISK-BAND            PIC X(10).
           05  MATURI-SCORE                PIC 9(05).
           05  MATURI-RATE-PERCENT         PIC 9(02)V9(03).
           05  MATURI-STATUS               PIC X(10).
           05  MATURI-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  MATURI-CUSTOMER-ID          PIC X(20).
           05  MATURI-UPDATED-AT           PIC X(26).
           05  MATURI-REGION               PIC X(10).
           05  MATURI-ACCOUNT-ID           PIC X(20).
           05  MATURI-ATTEMPTS             PIC 9(05).
           05  MATURI-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  MATURI-APPROVED-BY          PIC X(20).
           05  MATURI-DUE-DATE             PIC X(08).
           05  MATURI-EFFECTIVE-DATE       PIC X(08).
           05  MATURI-EXTERNAL-ID          PIC X(20).
           05  MATURI-CREATED-AT           PIC X(26).
           05  MATURI-REASON-CODE          PIC X(20).
           05  MATURI-PRODUCT-CODE         PIC X(20).
           05  MATURI-EXPIRY-DATE          PIC X(08).
           05  MATURI-TERM                 PIC 9(05).
           05  MATURI-NOTE                 PIC X(20).
