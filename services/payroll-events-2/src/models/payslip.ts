export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Payslip {
  id: string;
  productCode: string;
  reference: string;
  status?: string;
  note: string;
  ratePercent: number;
  currency?: string;
  branchCode: string;
  externalId: string;
  reasonCode?: string;
  expiryDate: string;
  limitAmount: number;
  dueDate?: string;
  updatedAt: string;
  effectiveDate: string;
  score?: number;
  feeAmount: number;
  riskBand: string;
  active?: boolean;
  amount: number;
  accountId: string;
  createdAt?: string;
  approvedBy: string;
  priority: number;
  region?: string;
  term: number;
  customerId: string;
  channel?: string;
  attempts: number;
}
