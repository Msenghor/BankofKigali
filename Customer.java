package loanmanagement;

public class Customer {

        private String customerId;
        private String customerName;
        private String nationalId;
        private String phoneNumber;

        public Customer() {
            this.customerId   = "C000";
            this.customerName = "Unknown";
            this.nationalId   = "0000000000000000";
            this.phoneNumber  = "0780000000";
        }

        public Customer(String customerId, String customerName,
                        String nationalId, String phoneNumber) {
            this.customerId   = customerId;
            this.customerName = customerName;
            this.nationalId   = nationalId;
            this.phoneNumber  = phoneNumber;
        }

        public String getCustomerId()   { return customerId; }
        public String getCustomerName() { return customerName; }
        public String getNationalId()   { return nationalId; }
        public String getPhoneNumber()  { return phoneNumber; }

        public void setCustomerId(String customerId)     { this.customerId = customerId; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }
        public void setNationalId(String nationalId)     { this.nationalId = nationalId; }
        public void setPhoneNumber(String phoneNumber)   { this.phoneNumber = phoneNumber; }

        @Override
        public String toString() {
            return "Customer ID   : " + customerId +
                    "\nName          : " + customerName +
                    "\nNational ID   : " + nationalId +
                    "\nPhone Number  : " + phoneNumber;
        }

}
