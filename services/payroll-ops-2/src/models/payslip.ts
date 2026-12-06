export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Payslip {
  id: string;
  reasonCode: string;
  expiryDate: string;
  currency?: string;
  accountId: string;
  priority: number;
  attempts?: number;
  note: string;
  createdAt: string;
  ratePercent?: number;
  status: string;
  active: boolean;
  feeAmount?: number;
  approvedBy: string;
  customerId: string;
  riskBand?: string;
  region: string;
  channel: string;
  reference?: string;
  dueDate: string;
  score: number;
  externalId?: string;
  branchCode: string;
  updatedAt: string;
  limitAmount?: number;
  effectiveDate: string;
  productCode: string;
  amount?: number;
  term: number;
}
