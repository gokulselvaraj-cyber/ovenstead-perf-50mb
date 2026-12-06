      * SIGNATRC - SIGNATURE RECORD
       01  SIGNAT-RECORD.
           05  SIGNAT-ID              PIC X(12).
           05  SIGNAT-PRIORITY             PIC 9(05).
           05  SIGNAT-CUSTOMER-ID          PIC X(20).
           05  SIGNAT-DUE-DATE             PIC X(08).
           05  SIGNAT-RISK-BAND            PIC X(10).
           05  SIGNAT-APPROVED-BY          PIC X(20).
           05  SIGNAT-RATE-PERCENT         PIC 9(02)V9(03).
           05  SIGNAT-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  SIGNAT-BRANCH-CODE          PIC X(20).
           05  SIGNAT-EXPIRY-DATE          PIC X(08).
           05  SIGNAT-CURRENCY             PIC X(20).
           05  SIGNAT-EFFECTIVE-DATE       PIC X(08).
           05  SIGNAT-NOTE                 PIC X(20).
           05  SIGNAT-EXTERNAL-ID          PIC X(20).
           05  SIGNAT-AMOUNT               PIC S9(11)V99 COMP-3.
           05  SIGNAT-STATUS               PIC X(10).
           05  SIGNAT-PRODUCT-CODE         PIC X(20).
           05  SIGNAT-ACTIVE               PIC X(01).
           05  SIGNAT-REASON-CODE          PIC X(20).
           05  SIGNAT-REGION               PIC X(10).
           05  SIGNAT-SCORE                PIC 9(05).
           05  SIGNAT-UPDATED-AT           PIC X(26).
           05  SIGNAT-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  SIGNAT-ATTEMPTS             PIC 9(05).
           05  SIGNAT-REFERENCE            PIC X(20).
           05  SIGNAT-ACCOUNT-ID           PIC X(20).
           05  SIGNAT-CREATED-AT           PIC X(26).
           05  SIGNAT-CHANNEL              PIC X(10).
           05  SIGNAT-TERM                 PIC 9(05).
