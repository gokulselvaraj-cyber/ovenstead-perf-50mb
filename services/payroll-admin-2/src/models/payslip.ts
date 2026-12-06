export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Payslip {
  id: string;
  reference: string;
  active: boolean;
  attempts?: number;
  currency: string;
  channel: string;
  reasonCode?: string;
  expiryDate: string;
  customerId: string;
  region?: string;
  ratePercent: number;
  amount: number;
  score?: number;
  term: number;
  externalId: string;
  accountId?: string;
  riskBand: string;
  dueDate: string;
  priority?: number;
  createdAt: string;
  branchCode: string;
  approvedBy?: string;
  feeAmount: number;
  productCode: string;
  limitAmount?: number;
  status: string;
  effectiveDate: string;
  updatedAt?: string;
  note: string;
}
