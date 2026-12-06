export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Payslip {
  id: string;
  updatedAt: string;
  effectiveDate: string;
  currency?: string;
  feeAmount: number;
  amount: number;
  region?: string;
  expiryDate: string;
  note: string;
  branchCode?: string;
  active: boolean;
  term: number;
  score?: number;
  channel: string;
  riskBand: string;
  reference?: string;
  ratePercent: number;
  reasonCode: string;
  limitAmount?: number;
  productCode: string;
  accountId: string;
  attempts?: number;
  status: string;
  customerId: string;
  approvedBy?: string;
  createdAt: string;
  priority: number;
  externalId?: string;
  dueDate: string;
}
