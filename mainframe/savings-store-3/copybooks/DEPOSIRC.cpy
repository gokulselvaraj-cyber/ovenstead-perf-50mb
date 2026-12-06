      * DEPOSIRC - DEPOSIT RECORD
       01  DEPOSI-RECORD.
           05  DEPOSI-ID              PIC X(12).
           05  DEPOSI-DUE-DATE             PIC X(08).
           05  DEPOSI-NOTE                 PIC X(20).
           05  DEPOSI-CREATED-AT           PIC X(26).
           05  DEPOSI-CURRENCY             PIC X(20).
           05  DEPOSI-EXTERNAL-ID          PIC X(20).
           05  DEPOSI-UPDATED-AT           PIC X(26).
           05  DEPOSI-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  DEPOSI-REGION               PIC X(10).
           05  DEPOSI-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  DEPOSI-EXPIRY-DATE          PIC X(08).
           05  DEPOSI-ACCOUNT-ID           PIC X(20).
           05  DEPOSI-ATTEMPTS             PIC 9(05).
           05  DEPOSI-PRODUCT-CODE         PIC X(20).
           05  DEPOSI-RISK-BAND            PIC X(10).
           05  DEPOSI-SCORE                PIC 9(05).
           05  DEPOSI-ACTIVE               PIC X(01).
           05  DEPOSI-PRIORITY             PIC 9(05).
           05  DEPOSI-REFERENCE            PIC X(20).
           05  DEPOSI-TERM                 PIC 9(05).
           05  DEPOSI-RATE-PERCENT         PIC 9(02)V9(03).
           05  DEPOSI-REASON-CODE          PIC X(20).
           05  DEPOSI-CUSTOMER-ID          PIC X(20).
           05  DEPOSI-BRANCH-CODE          PIC X(20).
           05  DEPOSI-STATUS               PIC X(10).
           05  DEPOSI-AMOUNT               PIC S9(11)V99 COMP-3.
           05  DEPOSI-APPROVED-BY          PIC X(20).
           05  DEPOSI-CHANNEL              PIC X(10).
           05  DEPOSI-EFFECTIVE-DATE       PIC X(08).
