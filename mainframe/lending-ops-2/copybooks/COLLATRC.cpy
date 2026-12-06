      * COLLATRC - COLLATERAL RECORD
       01  COLLAT-RECORD.
           05  COLLAT-ID              PIC X(12).
           05  COLLAT-RISK-BAND            PIC X(10).
           05  COLLAT-APPROVED-BY          PIC X(20).
           05  COLLAT-REFERENCE            PIC X(20).
           05  COLLAT-PRODUCT-CODE         PIC X(20).
           05  COLLAT-CURRENCY             PIC X(20).
           05  COLLAT-PRIORITY             PIC 9(05).
           05  COLLAT-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  COLLAT-ACTIVE               PIC X(01).
           05  COLLAT-EXTERNAL-ID          PIC X(20).
           05  COLLAT-EXPIRY-DATE          PIC X(08).
           05  COLLAT-ATTEMPTS             PIC 9(05).
           05  COLLAT-UPDATED-AT           PIC X(26).
           05  COLLAT-EFFECTIVE-DATE       PIC X(08).
           05  COLLAT-BRANCH-CODE          PIC X(20).
           05  COLLAT-DUE-DATE             PIC X(08).
           05  COLLAT-STATUS               PIC X(10).
           05  COLLAT-NOTE                 PIC X(20).
           05  COLLAT-RATE-PERCENT         PIC 9(02)V9(03).
           05  COLLAT-SCORE                PIC 9(05).
           05  COLLAT-TERM                 PIC 9(05).
           05  COLLAT-ACCOUNT-ID           PIC X(20).
           05  COLLAT-CUSTOMER-ID          PIC X(20).
           05  COLLAT-AMOUNT               PIC S9(11)V99 COMP-3.
           05  COLLAT-CHANNEL              PIC X(10).
           05  COLLAT-CREATED-AT           PIC X(26).
           05  COLLAT-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  COLLAT-REASON-CODE          PIC X(20).
           05  COLLAT-REGION               PIC X(10).
