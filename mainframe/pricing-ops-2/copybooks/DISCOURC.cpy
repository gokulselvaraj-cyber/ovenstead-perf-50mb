      * DISCOURC - DISCOUNT RECORD
       01  DISCOU-RECORD.
           05  DISCOU-ID              PIC X(12).
           05  DISCOU-DUE-DATE             PIC X(08).
           05  DISCOU-REGION               PIC X(10).
           05  DISCOU-STATUS               PIC X(10).
           05  DISCOU-CREATED-AT           PIC X(26).
           05  DISCOU-UPDATED-AT           PIC X(26).
           05  DISCOU-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  DISCOU-BRANCH-CODE          PIC X(20).
           05  DISCOU-ATTEMPTS             PIC 9(05).
           05  DISCOU-EXTERNAL-ID          PIC X(20).
           05  DISCOU-PRIORITY             PIC 9(05).
           05  DISCOU-CURRENCY             PIC X(20).
           05  DISCOU-EFFECTIVE-DATE       PIC X(08).
           05  DISCOU-CHANNEL              PIC X(10).
           05  DISCOU-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  DISCOU-NOTE                 PIC X(20).
           05  DISCOU-ACTIVE               PIC X(01).
           05  DISCOU-REFERENCE            PIC X(20).
           05  DISCOU-REASON-CODE          PIC X(20).
           05  DISCOU-TERM                 PIC 9(05).
           05  DISCOU-EXPIRY-DATE          PIC X(08).
           05  DISCOU-RISK-BAND            PIC X(10).
           05  DISCOU-ACCOUNT-ID           PIC X(20).
           05  DISCOU-RATE-PERCENT         PIC 9(02)V9(03).
           05  DISCOU-SCORE                PIC 9(05).
           05  DISCOU-PRODUCT-CODE         PIC X(20).
           05  DISCOU-APPROVED-BY          PIC X(20).
           05  DISCOU-CUSTOMER-ID          PIC X(20).
           05  DISCOU-AMOUNT               PIC S9(11)V99 COMP-3.
