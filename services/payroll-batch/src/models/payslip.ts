export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Payslip {
  id: string;
  branchCode: string;
  active: boolean;
  note?: string;
  reasonCode: string;
  limitAmount: number;
  amount?: number;
  dueDate: string;
  region: string;
  updatedAt?: string;
  approvedBy: string;
  externalId: string;
  reference?: string;
  accountId: string;
  currency: string;
  status?: string;
  effectiveDate: string;
  createdAt: string;
  riskBand?: string;
  expiryDate: string;
  priority: number;
  customerId?: string;
  channel: string;
  term: number;
  productCode?: string;
  score: number;
  feeAmount: number;
  attempts?: number;
  ratePercent: number;
}
