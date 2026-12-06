      * WATCHLRC - WATCHLIST RECORD
       01  WATCHL-RECORD.
           05  WATCHL-ID              PIC X(12).
           05  WATCHL-RISK-BAND            PIC X(10).
           05  WATCHL-ACTIVE               PIC X(01).
           05  WATCHL-BRANCH-CODE          PIC X(20).
           05  WATCHL-REASON-CODE          PIC X(20).
           05  WATCHL-NOTE                 PIC X(20).
           05  WATCHL-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  WATCHL-REGION               PIC X(10).
           05  WATCHL-EXTERNAL-ID          PIC X(20).
           05  WATCHL-STATUS               PIC X(10).
           05  WATCHL-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  WATCHL-CURRENCY             PIC X(20).
           05  WATCHL-CUSTOMER-ID          PIC X(20).
           05  WATCHL-RATE-PERCENT         PIC 9(02)V9(03).
           05  WATCHL-ACCOUNT-ID           PIC X(20).
           05  WATCHL-APPROVED-BY          PIC X(20).
           05  WATCHL-UPDATED-AT           PIC X(26).
           05  WATCHL-CHANNEL              PIC X(10).
           05  WATCHL-REFERENCE            PIC X(20).
           05  WATCHL-EXPIRY-DATE          PIC X(08).
           05  WATCHL-SCORE                PIC 9(05).
           05  WATCHL-AMOUNT               PIC S9(11)V99 COMP-3.
           05  WATCHL-DUE-DATE             PIC X(08).
           05  WATCHL-PRODUCT-CODE         PIC X(20).
           05  WATCHL-PRIORITY             PIC 9(05).
           05  WATCHL-ATTEMPTS             PIC 9(05).
           05  WATCHL-CREATED-AT           PIC X(26).
           05  WATCHL-EFFECTIVE-DATE       PIC X(08).
           05  WATCHL-TERM                 PIC 9(05).
