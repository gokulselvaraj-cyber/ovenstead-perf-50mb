      * APPOINRC - APPOINTMENT RECORD
       01  APPOIN-RECORD.
           05  APPOIN-ID              PIC X(12).
           05  APPOIN-NOTE                 PIC X(20).
           05  APPOIN-EXTERNAL-ID          PIC X(20).
           05  APPOIN-ACCOUNT-ID           PIC X(20).
           05  APPOIN-EXPIRY-DATE          PIC X(08).
           05  APPOIN-RATE-PERCENT         PIC 9(02)V9(03).
           05  APPOIN-ATTEMPTS             PIC 9(05).
           05  APPOIN-REASON-CODE          PIC X(20).
           05  APPOIN-ACTIVE               PIC X(01).
           05  APPOIN-CREATED-AT           PIC X(26).
           05  APPOIN-TERM                 PIC 9(05).
           05  APPOIN-APPROVED-BY          PIC X(20).
           05  APPOIN-CURRENCY             PIC X(20).
           05  APPOIN-SCORE                PIC 9(05).
           05  APPOIN-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  APPOIN-AMOUNT               PIC S9(11)V99 COMP-3.
           05  APPOIN-STATUS               PIC X(10).
           05  APPOIN-DUE-DATE             PIC X(08).
           05  APPOIN-BRANCH-CODE          PIC X(20).
           05  APPOIN-RISK-BAND            PIC X(10).
           05  APPOIN-PRIORITY             PIC 9(05).
           05  APPOIN-REFERENCE            PIC X(20).
           05  APPOIN-PRODUCT-CODE         PIC X(20).
           05  APPOIN-REGION               PIC X(10).
           05  APPOIN-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  APPOIN-UPDATED-AT           PIC X(26).
           05  APPOIN-CHANNEL              PIC X(10).
           05  APPOIN-EFFECTIVE-DATE       PIC X(08).
           05  APPOIN-CUSTOMER-ID          PIC X(20).
