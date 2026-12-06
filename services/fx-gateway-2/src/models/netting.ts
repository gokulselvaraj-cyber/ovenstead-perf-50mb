export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Netting {
  id: string;
  createdAt: string;
  effectiveDate: string;
  status?: string;
  limitAmount: number;
  attempts: number;
  accountId?: string;
  currency: string;
  externalId: string;
  reasonCode?: string;
  approvedBy: string;
  term: number;
  active?: boolean;
  feeAmount: number;
  note: string;
  reference?: string;
  ratePercent: number;
  productCode: string;
  region?: string;
  expiryDate: string;
  dueDate: string;
  customerId?: string;
  score: number;
  riskBand: string;
  amount?: number;
  updatedAt: string;
  channel: string;
  branchCode?: string;
  priority: number;
}
