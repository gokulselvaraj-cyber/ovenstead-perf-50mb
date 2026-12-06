      * DRAWDORC - DRAWDOWN RECORD
       01  DRAWDO-RECORD.
           05  DRAWDO-ID              PIC X(12).
           05  DRAWDO-EXPIRY-DATE          PIC X(08).
           05  DRAWDO-CUSTOMER-ID          PIC X(20).
           05  DRAWDO-SCORE                PIC 9(05).
           05  DRAWDO-CHANNEL              PIC X(10).
           05  DRAWDO-BRANCH-CODE          PIC X(20).
           05  DRAWDO-RISK-BAND            PIC X(10).
           05  DRAWDO-DUE-DATE             PIC X(08).
           05  DRAWDO-ATTEMPTS             PIC 9(05).
           05  DRAWDO-TERM                 PIC 9(05).
           05  DRAWDO-REGION               PIC X(10).
           05  DRAWDO-PRIORITY             PIC 9(05).
           05  DRAWDO-EFFECTIVE-DATE       PIC X(08).
           05  DRAWDO-PRODUCT-CODE         PIC X(20).
           05  DRAWDO-ACCOUNT-ID           PIC X(20).
           05  DRAWDO-EXTERNAL-ID          PIC X(20).
           05  DRAWDO-AMOUNT               PIC S9(11)V99 COMP-3.
           05  DRAWDO-REFERENCE            PIC X(20).
           05  DRAWDO-UPDATED-AT           PIC X(26).
           05  DRAWDO-NOTE                 PIC X(20).
           05  DRAWDO-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  DRAWDO-CURRENCY             PIC X(20).
           05  DRAWDO-CREATED-AT           PIC X(26).
           05  DRAWDO-APPROVED-BY          PIC X(20).
           05  DRAWDO-STATUS               PIC X(10).
           05  DRAWDO-ACTIVE               PIC X(01).
           05  DRAWDO-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  DRAWDO-REASON-CODE          PIC X(20).
           05  DRAWDO-RATE-PERCENT         PIC 9(02)V9(03).
