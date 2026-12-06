export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Payslip {
  id: string;
  currency: string;
  limitAmount: number;
  ratePercent?: number;
  note: string;
  region: string;
  branchCode?: string;
  productCode: string;
  riskBand: string;
  feeAmount?: number;
  score: number;
  dueDate: string;
  amount?: number;
  externalId: string;
  createdAt: string;
  approvedBy?: string;
  updatedAt: string;
  status: string;
  customerId?: string;
  effectiveDate: string;
  reasonCode: string;
  channel?: string;
  accountId: string;
  term: number;
  expiryDate?: string;
  active: boolean;
  reference: string;
  priority?: number;
  attempts: number;
}
