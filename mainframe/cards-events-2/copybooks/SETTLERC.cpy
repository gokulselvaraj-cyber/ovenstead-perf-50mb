      * SETTLERC - SETTLEMENT RECORD
       01  SETTLE-RECORD.
           05  SETTLE-ID              PIC X(12).
           05  SETTLE-REFERENCE            PIC X(20).
           05  SETTLE-TERM                 PIC 9(05).
           05  SETTLE-RISK-BAND            PIC X(10).
           05  SETTLE-SCORE                PIC 9(05).
           05  SETTLE-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  SETTLE-RATE-PERCENT         PIC 9(02)V9(03).
           05  SETTLE-EXPIRY-DATE          PIC X(08).
           05  SETTLE-BRANCH-CODE          PIC X(20).
           05  SETTLE-REASON-CODE          PIC X(20).
           05  SETTLE-ACCOUNT-ID           PIC X(20).
           05  SETTLE-AMOUNT               PIC S9(11)V99 COMP-3.
           05  SETTLE-UPDATED-AT           PIC X(26).
           05  SETTLE-DUE-DATE             PIC X(08).
           05  SETTLE-EXTERNAL-ID          PIC X(20).
           05  SETTLE-CREATED-AT           PIC X(26).
           05  SETTLE-NOTE                 PIC X(20).
           05  SETTLE-PRODUCT-CODE         PIC X(20).
           05  SETTLE-CUSTOMER-ID          PIC X(20).
           05  SETTLE-REGION               PIC X(10).
           05  SETTLE-EFFECTIVE-DATE       PIC X(08).
           05  SETTLE-ATTEMPTS             PIC 9(05).
           05  SETTLE-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  SETTLE-ACTIVE               PIC X(01).
           05  SETTLE-CHANNEL              PIC X(10).
           05  SETTLE-CURRENCY             PIC X(20).
           05  SETTLE-APPROVED-BY          PIC X(20).
           05  SETTLE-STATUS               PIC X(10).
           05  SETTLE-PRIORITY             PIC 9(05).
