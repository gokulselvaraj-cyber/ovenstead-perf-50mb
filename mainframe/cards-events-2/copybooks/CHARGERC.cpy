      * CHARGERC - CHARGEBACK RECORD
       01  CHARGE-RECORD.
           05  CHARGE-ID              PIC X(12).
           05  CHARGE-CURRENCY             PIC X(20).
           05  CHARGE-SCORE                PIC 9(05).
           05  CHARGE-BRANCH-CODE          PIC X(20).
           05  CHARGE-STATUS               PIC X(10).
           05  CHARGE-EXPIRY-DATE          PIC X(08).
           05  CHARGE-REFERENCE            PIC X(20).
           05  CHARGE-AMOUNT               PIC S9(11)V99 COMP-3.
           05  CHARGE-EFFECTIVE-DATE       PIC X(08).
           05  CHARGE-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  CHARGE-PRIORITY             PIC 9(05).
           05  CHARGE-CUSTOMER-ID          PIC X(20).
           05  CHARGE-ACTIVE               PIC X(01).
           05  CHARGE-UPDATED-AT           PIC X(26).
           05  CHARGE-CHANNEL              PIC X(10).
           05  CHARGE-APPROVED-BY          PIC X(20).
           05  CHARGE-ATTEMPTS             PIC 9(05).
           05  CHARGE-RISK-BAND            PIC X(10).
           05  CHARGE-CREATED-AT           PIC X(26).
           05  CHARGE-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  CHARGE-PRODUCT-CODE         PIC X(20).
           05  CHARGE-REASON-CODE          PIC X(20).
           05  CHARGE-EXTERNAL-ID          PIC X(20).
           05  CHARGE-NOTE                 PIC X(20).
           05  CHARGE-DUE-DATE             PIC X(08).
           05  CHARGE-REGION               PIC X(10).
           05  CHARGE-RATE-PERCENT         PIC 9(02)V9(03).
           05  CHARGE-TERM                 PIC 9(05).
           05  CHARGE-ACCOUNT-ID           PIC X(20).
