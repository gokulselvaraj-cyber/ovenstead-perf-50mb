      * RETENTRC - RETENTIONRULE RECORD
       01  RETENT-RECORD.
           05  RETENT-ID              PIC X(12).
           05  RETENT-REASON-CODE          PIC X(20).
           05  RETENT-ACTIVE               PIC X(01).
           05  RETENT-ACCOUNT-ID           PIC X(20).
           05  RETENT-RISK-BAND            PIC X(10).
           05  RETENT-CREATED-AT           PIC X(26).
           05  RETENT-REFERENCE            PIC X(20).
           05  RETENT-APPROVED-BY          PIC X(20).
           05  RETENT-TERM                 PIC 9(05).
           05  RETENT-EXTERNAL-ID          PIC X(20).
           05  RETENT-DUE-DATE             PIC X(08).
           05  RETENT-EFFECTIVE-DATE       PIC X(08).
           05  RETENT-CHANNEL              PIC X(10).
           05  RETENT-REGION               PIC X(10).
           05  RETENT-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  RETENT-CUSTOMER-ID          PIC X(20).
           05  RETENT-RATE-PERCENT         PIC 9(02)V9(03).
           05  RETENT-EXPIRY-DATE          PIC X(08).
           05  RETENT-STATUS               PIC X(10).
           05  RETENT-ATTEMPTS             PIC 9(05).
           05  RETENT-PRODUCT-CODE         PIC X(20).
           05  RETENT-CURRENCY             PIC X(20).
           05  RETENT-UPDATED-AT           PIC X(26).
           05  RETENT-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  RETENT-BRANCH-CODE          PIC X(20).
           05  RETENT-SCORE                PIC 9(05).
           05  RETENT-NOTE                 PIC X(20).
           05  RETENT-PRIORITY             PIC 9(05).
           05  RETENT-AMOUNT               PIC S9(11)V99 COMP-3.
