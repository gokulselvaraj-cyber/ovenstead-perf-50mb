      * ADDRESRC - ADDRESSPROOF RECORD
       01  ADDRES-RECORD.
           05  ADDRES-ID              PIC X(12).
           05  ADDRES-REASON-CODE          PIC X(20).
           05  ADDRES-EFFECTIVE-DATE       PIC X(08).
           05  ADDRES-CHANNEL              PIC X(10).
           05  ADDRES-BRANCH-CODE          PIC X(20).
           05  ADDRES-PRIORITY             PIC 9(05).
           05  ADDRES-CURRENCY             PIC X(20).
           05  ADDRES-UPDATED-AT           PIC X(26).
           05  ADDRES-REFERENCE            PIC X(20).
           05  ADDRES-SCORE                PIC 9(05).
           05  ADDRES-RISK-BAND            PIC X(10).
           05  ADDRES-ACTIVE               PIC X(01).
           05  ADDRES-STATUS               PIC X(10).
           05  ADDRES-EXTERNAL-ID          PIC X(20).
           05  ADDRES-REGION               PIC X(10).
           05  ADDRES-CUSTOMER-ID          PIC X(20).
           05  ADDRES-APPROVED-BY          PIC X(20).
           05  ADDRES-FEE-AMOUNT           PIC S9(11)V99 COMP-3.
           05  ADDRES-PRODUCT-CODE         PIC X(20).
           05  ADDRES-EXPIRY-DATE          PIC X(08).
           05  ADDRES-RATE-PERCENT         PIC 9(02)V9(03).
           05  ADDRES-NOTE                 PIC X(20).
           05  ADDRES-DUE-DATE             PIC X(08).
           05  ADDRES-LIMIT-AMOUNT         PIC S9(11)V99 COMP-3.
           05  ADDRES-ACCOUNT-ID           PIC X(20).
           05  ADDRES-TERM                 PIC 9(05).
           05  ADDRES-AMOUNT               PIC S9(11)V99 COMP-3.
           05  ADDRES-CREATED-AT           PIC X(26).
           05  ADDRES-ATTEMPTS             PIC 9(05).
