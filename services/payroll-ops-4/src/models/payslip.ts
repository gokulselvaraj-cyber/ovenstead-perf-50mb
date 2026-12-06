export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Payslip {
  id: string;
  accountId: string;
  score: number;
  riskBand?: string;
  attempts: number;
  note: string;
  expiryDate?: string;
  feeAmount: number;
  dueDate: string;
  updatedAt?: string;
  channel: string;
  amount: number;
  createdAt?: string;
  currency: string;
  branchCode: string;
  externalId?: string;
  ratePercent: number;
  customerId: string;
  approvedBy?: string;
  region: string;
  reference: string;
  productCode?: string;
  effectiveDate: string;
  active: boolean;
  term?: number;
  reasonCode: string;
  priority: number;
  limitAmount?: number;
  status: string;
}
