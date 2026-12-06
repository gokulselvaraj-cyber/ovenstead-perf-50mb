      * CARDLIRC - CARDLIMIT RECORD
       01  CARDLI-RECORD.
           05  CARDLI-ID              PIC X(12).
           05  CARDLI-APPROVED-BY          PIC X(20).
           05  CARDLI-RATE-PERCENT         PIC 9(02)V9(03).
           05  CARDLI-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  CARDLI-STATUS               PIC X(10).
           05  CARDLI-PRIORITY             PIC 9(05).
           05  CARDLI-CUSTOMER-ID          PIC X(20).
           05  CARDLI-ACCOUNT-ID           PIC X(20).
           05  CARDLI-CREATED-AT           PIC X(26).
           05  CARDLI-AMOUNT               PIC S9(11)V99 COMP-3.
           05  CARDLI-SCORE                PIC 9(05).
           05  CARDLI-TERM                 PIC 9(05).
           05  CARDLI-REFERENCE            PIC X(20).
           05  CARDLI-PRODUCT-CODE         PIC X(20).
           05  CARDLI-CHANNEL              PIC X(10).
           05  CARDLI-CURRENCY             PIC X(20).
           05  CARDLI-EXPIRY-DATE          PIC X(08).
           05  CARDLI-ATTEMPTS             PIC 9(05).
           05  CARDLI-ACTIVE               PIC X(01).
           05  CARDLI-EFFECTIVE-DATE       PIC X(08).
           05  CARDLI-RISK-BAND            PIC X(10).
           05  CARDLI-NOTE                 PIC X(20).
           05  CARDLI-UPDATED-AT           PIC X(26).
           05  CARDLI-DUE-DATE             PIC X(08).
           05  CARDLI-REGION               PIC X(10).
           05  CARDLI-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  CARDLI-EXTERNAL-ID          PIC X(20).
           05  CARDLI-REASON-CODE          PIC X(20).
           05  CARDLI-BRANCH-CODE          PIC X(20).
