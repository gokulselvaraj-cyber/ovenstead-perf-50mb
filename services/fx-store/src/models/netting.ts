export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Netting {
  id: string;
  channel: string;
  customerId: string;
  branchCode?: string;
  accountId: string;
  term: number;
  expiryDate?: string;
  productCode: string;
  limitAmount: number;
  riskBand?: string;
  status: string;
  currency: string;
  active?: boolean;
  score: number;
  note: string;
  externalId?: string;
  effectiveDate: string;
  createdAt: string;
  region?: string;
  amount: number;
  priority: number;
  reasonCode?: string;
  approvedBy: string;
  updatedAt: string;
  dueDate?: string;
  feeAmount: number;
  reference: string;
  attempts?: number;
  ratePercent: number;
}
