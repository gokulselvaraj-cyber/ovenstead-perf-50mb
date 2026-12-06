      * DISPUTRC - DISPUTE RECORD
       01  DISPUT-RECORD.
           05  DISPUT-ID              PIC X(12).
           05  DISPUT-REGION               PIC X(10).
           05  DISPUT-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  DISPUT-EXTERNAL-ID          PIC X(20).
           05  DISPUT-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  DISPUT-CREATED-AT           PIC X(26).
           05  DISPUT-RISK-BAND            PIC X(10).
           05  DISPUT-REFERENCE            PIC X(20).
           05  DISPUT-CURRENCY             PIC X(20).
           05  DISPUT-APPROVED-BY          PIC X(20).
           05  DISPUT-NOTE                 PIC X(20).
           05  DISPUT-EFFECTIVE-DATE       PIC X(08).
           05  DISPUT-EXPIRY-DATE          PIC X(08).
           05  DISPUT-UPDATED-AT           PIC X(26).
           05  DISPUT-CHANNEL              PIC X(10).
           05  DISPUT-STATUS               PIC X(10).
           05  DISPUT-DUE-DATE             PIC X(08).
           05  DISPUT-TERM                 PIC 9(05).
           05  DISPUT-ATTEMPTS             PIC 9(05).
           05  DISPUT-PRODUCT-CODE         PIC X(20).
           05  DISPUT-ACTIVE               PIC X(01).
           05  DISPUT-AMOUNT               PIC S9(11)V99 COMP-3.
           05  DISPUT-PRIORITY             PIC 9(05).
           05  DISPUT-SCORE                PIC 9(05).
           05  DISPUT-BRANCH-CODE          PIC X(20).
           05  DISPUT-ACCOUNT-ID           PIC X(20).
           05  DISPUT-CUSTOMER-ID          PIC X(20).
           05  DISPUT-REASON-CODE          PIC X(20).
           05  DISPUT-RATE-PERCENT         PIC 9(02)V9(03).
