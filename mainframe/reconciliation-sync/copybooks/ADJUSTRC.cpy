      * ADJUSTRC - ADJUSTMENT RECORD
       01  ADJUST-RECORD.
           05  ADJUST-ID              PIC X(12).
           05  ADJUST-PRIORITY             PIC 9(05).
           05  ADJUST-DUE-DATE             PIC X(08).
           05  ADJUST-CHANNEL              PIC X(10).
           05  ADJUST-ACTIVE               PIC X(01).
           05  ADJUST-TERM                 PIC 9(05).
           05  ADJUST-NOTE                 PIC X(20).
           05  ADJUST-EXTERNAL-ID          PIC X(20).
           05  ADJUST-SCORE                PIC 9(05).
           05  ADJUST-BRANCH-CODE          PIC X(20).
           05  ADJUST-REGION               PIC X(10).
           05  ADJUST-EXPIRY-DATE          PIC X(08).
           05  ADJUST-UPDATED-AT           PIC X(26).
           05  ADJUST-ACCOUNT-ID           PIC X(20).
           05  ADJUST-ATTEMPTS             PIC 9(05).
           05  ADJUST-CUSTOMER-ID          PIC X(20).
           05  ADJUST-EFFECTIVE-DATE       PIC X(08).
           05  ADJUST-RATE-PERCENT         PIC 9(02)V9(03).
           05  ADJUST-REASON-CODE          PIC X(20).
           05  ADJUST-CURRENCY             PIC X(20).
           05  ADJUST-PRODUCT-CODE         PIC X(20).
           05  ADJUST-CREATED-AT           PIC X(26).
           05  ADJUST-REFERENCE            PIC X(20).
           05  ADJUST-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  ADJUST-AMOUNT               PIC S9(11)V99 COMP-3.
           05  ADJUST-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  ADJUST-APPROVED-BY          PIC X(20).
           05  ADJUST-STATUS               PIC X(10).
           05  ADJUST-RISK-BAND            PIC X(10).
