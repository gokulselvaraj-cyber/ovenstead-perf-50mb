export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Payslip {
  id: string;
  expiryDate: string;
  branchCode: string;
  active?: boolean;
  status: string;
  customerId: string;
  currency?: string;
  term: number;
  channel: string;
  createdAt?: string;
  score: number;
  attempts: number;
  externalId?: string;
  approvedBy: string;
  productCode: string;
  reference?: string;
  effectiveDate: string;
  updatedAt: string;
  accountId?: string;
  feeAmount: number;
  priority: number;
  reasonCode?: string;
  riskBand: string;
  limitAmount: number;
  note?: string;
  amount: number;
  ratePercent: number;
  dueDate?: string;
  region: string;
}
