      * PRICEBRC - PRICEBOOK RECORD
       01  PRICEB-RECORD.
           05  PRICEB-ID              PIC X(12).
           05  PRICEB-EFFECTIVE-DATE       PIC X(08).
           05  PRICEB-EXPIRY-DATE          PIC X(08).
           05  PRICEB-DUE-DATE             PIC X(08).
           05  PRICEB-CURRENCY             PIC X(20).
           05  PRICEB-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  PRICEB-BRANCH-CODE          PIC X(20).
           05  PRICEB-APPROVED-BY          PIC X(20).
           05  PRICEB-RISK-BAND            PIC X(10).
           05  PRICEB-EXTERNAL-ID          PIC X(20).
           05  PRICEB-TERM                 PIC 9(05).
           05  PRICEB-PRIORITY             PIC 9(05).
           05  PRICEB-ACTIVE               PIC X(01).
           05  PRICEB-REFERENCE            PIC X(20).
           05  PRICEB-REASON-CODE          PIC X(20).
           05  PRICEB-PRODUCT-CODE         PIC X(20).
           05  PRICEB-AMOUNT               PIC S9(11)V99 COMP-3.
           05  PRICEB-SCORE                PIC 9(05).
           05  PRICEB-ACCOUNT-ID           PIC X(20).
           05  PRICEB-UPDATED-AT           PIC X(26).
           05  PRICEB-REGION               PIC X(10).
           05  PRICEB-RATE-PERCENT         PIC 9(02)V9(03).
           05  PRICEB-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  PRICEB-CREATED-AT           PIC X(26).
           05  PRICEB-STATUS               PIC X(10).
           05  PRICEB-ATTEMPTS             PIC 9(05).
           05  PRICEB-NOTE                 PIC X(20).
           05  PRICEB-CHANNEL              PIC X(10).
           05  PRICEB-CUSTOMER-ID          PIC X(20).
