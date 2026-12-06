      * CONTACRC - CONTACTATTEMPT RECORD
       01  CONTAC-RECORD.
           05  CONTAC-ID              PIC X(12).
           05  CONTAC-EFFECTIVE-DATE       PIC X(08).
           05  CONTAC-REFERENCE            PIC X(20).
           05  CONTAC-EXTERNAL-ID          PIC X(20).
           05  CONTAC-REASON-CODE          PIC X(20).
           05  CONTAC-UPDATED-AT           PIC X(26).
           05  CONTAC-SCORE                PIC 9(05).
           05  CONTAC-STATUS               PIC X(10).
           05  CONTAC-ATTEMPTS             PIC 9(05).
           05  CONTAC-TERM                 PIC 9(05).
           05  CONTAC-RATE-PERCENT         PIC 9(02)V9(03).
           05  CONTAC-REGION               PIC X(10).
           05  CONTAC-NOTE                 PIC X(20).
           05  CONTAC-PRIORITY             PIC 9(05).
           05  CONTAC-EXPIRY-DATE          PIC X(08).
           05  CONTAC-CURRENCY             PIC X(20).
           05  CONTAC-CUSTOMER-ID          PIC X(20).
           05  CONTAC-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  CONTAC-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  CONTAC-RISK-BAND            PIC X(10).
           05  CONTAC-PRODUCT-CODE         PIC X(20).
           05  CONTAC-CHANNEL              PIC X(10).
           05  CONTAC-CREATED-AT           PIC X(26).
           05  CONTAC-DUE-DATE             PIC X(08).
           05  CONTAC-AMOUNT               PIC S9(11)V99 COMP-3.
           05  CONTAC-APPROVED-BY          PIC X(20).
           05  CONTAC-BRANCH-CODE          PIC X(20).
           05  CONTAC-ACCOUNT-ID           PIC X(20).
           05  CONTAC-ACTIVE               PIC X(01).
