      * WITHDRRC - WITHDRAWAL RECORD
       01  WITHDR-RECORD.
           05  WITHDR-ID              PIC X(12).
           05  WITHDR-STATUS               PIC X(10).
           05  WITHDR-EXPIRY-DATE          PIC X(08).
           05  WITHDR-REASON-CODE          PIC X(20).
           05  WITHDR-EXTERNAL-ID          PIC X(20).
           05  WITHDR-REFERENCE            PIC X(20).
           05  WITHDR-APPROVED-BY          PIC X(20).
           05  WITHDR-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  WITHDR-ATTEMPTS             PIC 9(05).
           05  WITHDR-RATE-PERCENT         PIC 9(02)V9(03).
           05  WITHDR-ACTIVE               PIC X(01).
           05  WITHDR-TERM                 PIC 9(05).
           05  WITHDR-REGION               PIC X(10).
           05  WITHDR-CURRENCY             PIC X(20).
           05  WITHDR-CHANNEL              PIC X(10).
           05  WITHDR-PRODUCT-CODE         PIC X(20).
           05  WITHDR-AMOUNT               PIC S9(11)V99 COMP-3.
           05  WITHDR-NOTE                 PIC X(20).
           05  WITHDR-ACCOUNT-ID           PIC X(20).
           05  WITHDR-CREATED-AT           PIC X(26).
           05  WITHDR-SCORE                PIC 9(05).
           05  WITHDR-CUSTOMER-ID          PIC X(20).
           05  WITHDR-RISK-BAND            PIC X(10).
           05  WITHDR-EFFECTIVE-DATE       PIC X(08).
           05  WITHDR-PRIORITY             PIC 9(05).
           05  WITHDR-UPDATED-AT           PIC X(26).
           05  WITHDR-BRANCH-CODE          PIC X(20).
           05  WITHDR-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  WITHDR-DUE-DATE             PIC X(08).
