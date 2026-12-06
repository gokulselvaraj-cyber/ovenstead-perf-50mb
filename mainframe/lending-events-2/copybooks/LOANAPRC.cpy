      * LOANAPRC - LOANAPPLICATION RECORD
       01  LOANAP-RECORD.
           05  LOANAP-ID              PIC X(12).
           05  LOANAP-REGION               PIC X(10).
           05  LOANAP-DUE-DATE             PIC X(08).
           05  LOANAP-CUSTOMER-ID          PIC X(20).
           05  LOANAP-EXTERNAL-ID          PIC X(20).
           05  LOANAP-ATTEMPTS             PIC 9(05).
           05  LOANAP-REASON-CODE          PIC X(20).
           05  LOANAP-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  LOANAP-SCORE                PIC 9(05).
           05  LOANAP-BRANCH-CODE          PIC X(20).
           05  LOANAP-PRODUCT-CODE         PIC X(20).
           05  LOANAP-APPROVED-BY          PIC X(20).
           05  LOANAP-REFERENCE            PIC X(20).
           05  LOANAP-EXPIRY-DATE          PIC X(08).
           05  LOANAP-PRIORITY             PIC 9(05).
           05  LOANAP-RATE-PERCENT         PIC 9(02)V9(03).
           05  LOANAP-UPDATED-AT           PIC X(26).
           05  LOANAP-RISK-BAND            PIC X(10).
           05  LOANAP-CHANNEL              PIC X(10).
           05  LOANAP-STATUS               PIC X(10).
           05  LOANAP-CREATED-AT           PIC X(26).
           05  LOANAP-NOTE                 PIC X(20).
           05  LOANAP-ACCOUNT-ID           PIC X(20).
           05  LOANAP-EFFECTIVE-DATE       PIC X(08).
           05  LOANAP-ACTIVE               PIC X(01).
           05  LOANAP-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  LOANAP-CURRENCY             PIC X(20).
           05  LOANAP-TERM                 PIC 9(05).
           05  LOANAP-AMOUNT               PIC S9(11)V99 COMP-3.
