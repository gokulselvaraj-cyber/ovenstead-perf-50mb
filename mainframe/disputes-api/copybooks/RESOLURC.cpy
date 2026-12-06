      * RESOLURC - RESOLUTION RECORD
       01  RESOLU-RECORD.
           05  RESOLU-ID              PIC X(12).
           05  RESOLU-EFFECTIVE-DATE       PIC X(08).
           05  RESOLU-BRANCH-CODE          PIC X(20).
           05  RESOLU-EXTERNAL-ID          PIC X(20).
           05  RESOLU-NOTE                 PIC X(20).
           05  RESOLU-CHANNEL              PIC X(10).
           05  RESOLU-CUSTOMER-ID          PIC X(20).
           05  RESOLU-STATUS               PIC X(10).
           05  RESOLU-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  RESOLU-APPROVED-BY          PIC X(20).
           05  RESOLU-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  RESOLU-CREATED-AT           PIC X(26).
           05  RESOLU-SCORE                PIC 9(05).
           05  RESOLU-PRODUCT-CODE         PIC X(20).
           05  RESOLU-RATE-PERCENT         PIC 9(02)V9(03).
           05  RESOLU-TERM                 PIC 9(05).
           05  RESOLU-REASON-CODE          PIC X(20).
           05  RESOLU-REFERENCE            PIC X(20).
           05  RESOLU-ACTIVE               PIC X(01).
           05  RESOLU-ATTEMPTS             PIC 9(05).
           05  RESOLU-EXPIRY-DATE          PIC X(08).
           05  RESOLU-RISK-BAND            PIC X(10).
           05  RESOLU-AMOUNT               PIC S9(11)V99 COMP-3.
           05  RESOLU-UPDATED-AT           PIC X(26).
           05  RESOLU-CURRENCY             PIC X(20).
           05  RESOLU-ACCOUNT-ID           PIC X(20).
           05  RESOLU-DUE-DATE             PIC X(08).
           05  RESOLU-PRIORITY             PIC 9(05).
           05  RESOLU-REGION               PIC X(10).
