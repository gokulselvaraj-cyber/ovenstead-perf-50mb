      * BRANCHRC - BRANCH RECORD
       01  BRANCH-RECORD.
           05  BRANCH-ID              PIC X(12).
           05  BRANCH-APPROVED-BY          PIC X(20).
           05  BRANCH-TERM                 PIC 9(05).
           05  BRANCH-RATE-PERCENT         PIC 9(02)V9(03).
           05  BRANCH-CHANNEL              PIC X(10).
           05  BRANCH-SCORE                PIC 9(05).
           05  BRANCH-CURRENCY             PIC X(20).
           05  BRANCH-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  BRANCH-RISK-BAND            PIC X(10).
           05  BRANCH-BRANCH-CODE          PIC X(20).
           05  BRANCH-ACCOUNT-ID           PIC X(20).
           05  BRANCH-CUSTOMER-ID          PIC X(20).
           05  BRANCH-AMOUNT               PIC S9(11)V99 COMP-3.
           05  BRANCH-DUE-DATE             PIC X(08).
           05  BRANCH-PRODUCT-CODE         PIC X(20).
           05  BRANCH-REFERENCE            PIC X(20).
           05  BRANCH-REASON-CODE          PIC X(20).
           05  BRANCH-NOTE                 PIC X(20).
           05  BRANCH-EXPIRY-DATE          PIC X(08).
           05  BRANCH-REGION               PIC X(10).
           05  BRANCH-ACTIVE               PIC X(01).
           05  BRANCH-PRIORITY             PIC 9(05).
           05  BRANCH-STATUS               PIC X(10).
           05  BRANCH-EXTERNAL-ID          PIC X(20).
           05  BRANCH-CREATED-AT           PIC X(26).
           05  BRANCH-ATTEMPTS             PIC 9(05).
           05  BRANCH-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  BRANCH-EFFECTIVE-DATE       PIC X(08).
           05  BRANCH-UPDATED-AT           PIC X(26).
