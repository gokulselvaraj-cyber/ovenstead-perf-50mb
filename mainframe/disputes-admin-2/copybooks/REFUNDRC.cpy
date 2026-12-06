      * REFUNDRC - REFUND RECORD
       01  REFUND-RECORD.
           05  REFUND-ID              PIC X(12).
           05  REFUND-CURRENCY             PIC X(20).
           05  REFUND-PRODUCT-CODE         PIC X(20).
           05  REFUND-BRANCH-CODE          PIC X(20).
           05  REFUND-RISK-BAND            PIC X(10).
           05  REFUND-CREATED-AT           PIC X(26).
           05  REFUND-REGION               PIC X(10).
           05  REFUND-ACCOUNT-ID           PIC X(20).
           05  REFUND-EFFECTIVE-DATE       PIC X(08).
           05  REFUND-EXPIRY-DATE          PIC X(08).
           05  REFUND-REASON-CODE          PIC X(20).
           05  REFUND-NOTE                 PIC X(20).
           05  REFUND-STATUS               PIC X(10).
           05  REFUND-PRIORITY             PIC 9(05).
           05  REFUND-ACTIVE               PIC X(01).
           05  REFUND-TERM                 PIC 9(05).
           05  REFUND-CHANNEL              PIC X(10).
           05  REFUND-DUE-DATE             PIC X(08).
           05  REFUND-REFERENCE            PIC X(20).
           05  REFUND-AMOUNT               PIC S9(11)V99 COMP-3.
           05  REFUND-RATE-PERCENT         PIC 9(02)V9(03).
           05  REFUND-UPDATED-AT           PIC X(26).
           05  REFUND-CUSTOMER-ID          PIC X(20).
           05  REFUND-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  REFUND-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  REFUND-ATTEMPTS             PIC 9(05).
           05  REFUND-APPROVED-BY          PIC X(20).
           05  REFUND-EXTERNAL-ID          PIC X(20).
           05  REFUND-SCORE                PIC 9(05).
