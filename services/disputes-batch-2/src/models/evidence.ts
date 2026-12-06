export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Evidence {
  id: string;
  feeAmount: number;
  limitAmount: number;
  dueDate?: string;
  ratePercent: number;
  priority: number;
  note?: string;
  branchCode: string;
  reference: string;
  customerId?: string;
  updatedAt: string;
  score: number;
  productCode?: string;
  approvedBy: string;
  status: string;
  accountId?: string;
  reasonCode: string;
  channel: string;
  externalId?: string;
  createdAt: string;
  expiryDate: string;
  active?: boolean;
  amount: number;
  riskBand: string;
  attempts?: number;
  currency: string;
  region: string;
  effectiveDate?: string;
  term: number;
}
