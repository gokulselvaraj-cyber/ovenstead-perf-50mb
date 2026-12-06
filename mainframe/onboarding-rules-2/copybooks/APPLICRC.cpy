      * APPLICRC - APPLICANT RECORD
       01  APPLIC-RECORD.
           05  APPLIC-ID              PIC X(12).
           05  APPLIC-EFFECTIVE-DATE       PIC X(08).
           05  APPLIC-PRODUCT-CODE         PIC X(20).
           05  APPLIC-BRANCH-CODE          PIC X(20).
           05  APPLIC-CREATED-AT           PIC X(26).
           05  APPLIC-RISK-BAND            PIC X(10).
           05  APPLIC-UPDATED-AT           PIC X(26).
           05  APPLIC-STATUS               PIC X(10).
           05  APPLIC-RATE-PERCENT         PIC 9(02)V9(03).
           05  APPLIC-EXTERNAL-ID          PIC X(20).
           05  APPLIC-APPROVED-BY          PIC X(20).
           05  APPLIC-ACTIVE               PIC X(01).
           05  APPLIC-REASON-CODE          PIC X(20).
           05  APPLIC-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  APPLIC-CURRENCY             PIC X(20).
           05  APPLIC-REGION               PIC X(10).
           05  APPLIC-REFERENCE            PIC X(20).
           05  APPLIC-EXPIRY-DATE          PIC X(08).
           05  APPLIC-NOTE                 PIC X(20).
           05  APPLIC-PRIORITY             PIC 9(05).
           05  APPLIC-ACCOUNT-ID           PIC X(20).
           05  APPLIC-AMOUNT               PIC S9(11)V99 COMP-3.
           05  APPLIC-CUSTOMER-ID          PIC X(20).
           05  APPLIC-SCORE                PIC 9(05).
           05  APPLIC-TERM                 PIC 9(05).
           05  APPLIC-ATTEMPTS             PIC 9(05).
           05  APPLIC-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  APPLIC-DUE-DATE             PIC X(08).
           05  APPLIC-CHANNEL              PIC X(10).
