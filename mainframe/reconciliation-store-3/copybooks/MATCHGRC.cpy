      * MATCHGRC - MATCHGROUP RECORD
       01  MATCHG-RECORD.
           05  MATCHG-ID              PIC X(12).
           05  MATCHG-ACCOUNT-ID           PIC X(20).
           05  MATCHG-ACTIVE               PIC X(01).
           05  MATCHG-DUE-DATE             PIC X(08).
           05  MATCHG-PRIORITY             PIC 9(05).
           05  MATCHG-CURRENCY             PIC X(20).
           05  MATCHG-PRODUCT-CODE         PIC X(20).
           05  MATCHG-UPDATED-AT           PIC X(26).
           05  MATCHG-AMOUNT               PIC S9(11)V99 COMP-3.
           05  MATCHG-REFERENCE            PIC X(20).
           05  MATCHG-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  MATCHG-EXPIRY-DATE          PIC X(08).
           05  MATCHG-SCORE                PIC 9(05).
           05  MATCHG-BRANCH-CODE          PIC X(20).
           05  MATCHG-CREATED-AT           PIC X(26).
           05  MATCHG-RATE-PERCENT         PIC 9(02)V9(03).
           05  MATCHG-RISK-BAND            PIC X(10).
           05  MATCHG-STATUS               PIC X(10).
           05  MATCHG-REGION               PIC X(10).
           05  MATCHG-APPROVED-BY          PIC X(20).
           05  MATCHG-CHANNEL              PIC X(10).
           05  MATCHG-REASON-CODE          PIC X(20).
           05  MATCHG-EFFECTIVE-DATE       PIC X(08).
           05  MATCHG-CUSTOMER-ID          PIC X(20).
           05  MATCHG-ATTEMPTS             PIC 9(05).
           05  MATCHG-EXTERNAL-ID          PIC X(20).
           05  MATCHG-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  MATCHG-NOTE                 PIC X(20).
           05  MATCHG-TERM                 PIC 9(05).
