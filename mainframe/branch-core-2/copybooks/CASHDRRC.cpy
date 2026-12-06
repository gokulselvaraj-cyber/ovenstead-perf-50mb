      * CASHDRRC - CASHDRAWER RECORD
       01  CASHDR-RECORD.
           05  CASHDR-ID              PIC X(12).
           05  CASHDR-ATTEMPTS             PIC 9(05).
           05  CASHDR-NOTE                 PIC X(20).
           05  CASHDR-ACCOUNT-ID           PIC X(20).
           05  CASHDR-REGION               PIC X(10).
           05  CASHDR-EFFECTIVE-DATE       PIC X(08).
           05  CASHDR-TERM                 PIC 9(05).
           05  CASHDR-PRIORITY             PIC 9(05).
           05  CASHDR-AMOUNT               PIC S9(11)V99 COMP-3.
           05  CASHDR-ACTIVE               PIC X(01).
           05  CASHDR-RATE-PERCENT         PIC 9(02)V9(03).
           05  CASHDR-APPROVED-BY          PIC X(20).
           05  CASHDR-CURRENCY             PIC X(20).
           05  CASHDR-STATUS               PIC X(10).
           05  CASHDR-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  CASHDR-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  CASHDR-EXTERNAL-ID          PIC X(20).
           05  CASHDR-EXPIRY-DATE          PIC X(08).
           05  CASHDR-CUSTOMER-ID          PIC X(20).
           05  CASHDR-BRANCH-CODE          PIC X(20).
           05  CASHDR-REASON-CODE          PIC X(20).
           05  CASHDR-DUE-DATE             PIC X(08).
           05  CASHDR-CHANNEL              PIC X(10).
           05  CASHDR-UPDATED-AT           PIC X(26).
           05  CASHDR-REFERENCE            PIC X(20).
           05  CASHDR-SCORE                PIC 9(05).
           05  CASHDR-RISK-BAND            PIC X(10).
           05  CASHDR-PRODUCT-CODE         PIC X(20).
           05  CASHDR-CREATED-AT           PIC X(26).
