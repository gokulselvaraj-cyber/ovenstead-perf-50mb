export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Maturity {
  id: string;
  score: number;
  amount: number;
  feeAmount?: number;
  priority: number;
  expiryDate: string;
  term?: number;
  createdAt: string;
  customerId: string;
  reference?: string;
  reasonCode: string;
  updatedAt: string;
  currency?: string;
  effectiveDate: string;
  approvedBy: string;
  branchCode?: string;
  attempts: number;
  note: string;
  dueDate?: string;
  channel: string;
  accountId: string;
  active?: boolean;
  externalId: string;
  ratePercent: number;
  region?: string;
  limitAmount: number;
  status: string;
  riskBand?: string;
  productCode: string;
}
