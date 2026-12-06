      * TARIFFRC - TARIFF RECORD
       01  TARIFF-RECORD.
           05  TARIFF-ID              PIC X(12).
           05  TARIFF-PRODUCT-CODE         PIC X(20).
           05  TARIFF-EXTERNAL-ID          PIC X(20).
           05  TARIFF-ACCOUNT-ID           PIC X(20).
           05  TARIFF-CURRENCY             PIC X(20).
           05  TARIFF-PRIORITY             PIC 9(05).
           05  TARIFF-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  TARIFF-CHANNEL              PIC X(10).
           05  TARIFF-RISK-BAND            PIC X(10).
           05  TARIFF-TERM                 PIC 9(05).
           05  TARIFF-REASON-CODE          PIC X(20).
           05  TARIFF-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  TARIFF-APPROVED-BY          PIC X(20).
           05  TARIFF-REGION               PIC X(10).
           05  TARIFF-EFFECTIVE-DATE       PIC X(08).
           05  TARIFF-AMOUNT               PIC S9(11)V99 COMP-3.
           05  TARIFF-STATUS               PIC X(10).
           05  TARIFF-REFERENCE            PIC X(20).
           05  TARIFF-DUE-DATE             PIC X(08).
           05  TARIFF-UPDATED-AT           PIC X(26).
           05  TARIFF-CUSTOMER-ID          PIC X(20).
           05  TARIFF-NOTE                 PIC X(20).
           05  TARIFF-ACTIVE               PIC X(01).
           05  TARIFF-CREATED-AT           PIC X(26).
           05  TARIFF-SCORE                PIC 9(05).
           05  TARIFF-RATE-PERCENT         PIC 9(02)V9(03).
           05  TARIFF-BRANCH-CODE          PIC X(20).
           05  TARIFF-ATTEMPTS             PIC 9(05).
           05  TARIFF-EXPIRY-DATE          PIC X(08).
