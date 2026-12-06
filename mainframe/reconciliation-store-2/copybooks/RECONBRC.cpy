      * RECONBRC - RECONBREAK RECORD
       01  RECONB-RECORD.
           05  RECONB-ID              PIC X(12).
           05  RECONB-REASON-CODE          PIC X(20).
           05  RECONB-ACCOUNT-ID           PIC X(20).
           05  RECONB-TERM                 PIC 9(05).
           05  RECONB-EXTERNAL-ID          PIC X(20).
           05  RECONB-PRODUCT-CODE         PIC X(20).
           05  RECONB-EXPIRY-DATE          PIC X(08).
           05  RECONB-ACTIVE               PIC X(01).
           05  RECONB-RISK-BAND            PIC X(10).
           05  RECONB-EFFECTIVE-DATE       PIC X(08).
           05  RECONB-STATUS               PIC X(10).
           05  RECONB-NOTE                 PIC X(20).
           05  RECONB-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  RECONB-ATTEMPTS             PIC 9(05).
           05  RECONB-SCORE                PIC 9(05).
           05  RECONB-CUSTOMER-ID          PIC X(20).
           05  RECONB-RATE-PERCENT         PIC 9(02)V9(03).
           05  RECONB-PRIORITY             PIC 9(05).
           05  RECONB-CHANNEL              PIC X(10).
           05  RECONB-AMOUNT               PIC S9(11)V99 COMP-3.
           05  RECONB-REGION               PIC X(10).
           05  RECONB-CURRENCY             PIC X(20).
           05  RECONB-BRANCH-CODE          PIC X(20).
           05  RECONB-UPDATED-AT           PIC X(26).
           05  RECONB-APPROVED-BY          PIC X(20).
           05  RECONB-CREATED-AT           PIC X(26).
           05  RECONB-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  RECONB-DUE-DATE             PIC X(08).
           05  RECONB-REFERENCE            PIC X(20).
