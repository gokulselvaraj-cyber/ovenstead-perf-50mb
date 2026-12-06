export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Redemption {
  id: string;
  customerId: string;
  term: number;
  channel?: string;
  riskBand: string;
  createdAt: string;
  ratePercent?: number;
  branchCode: string;
  feeAmount: number;
  approvedBy?: string;
  priority: number;
  limitAmount: number;
  reasonCode?: string;
  externalId: string;
  dueDate: string;
  attempts?: number;
  expiryDate: string;
  status: string;
  amount?: number;
  currency: string;
  region: string;
  active?: boolean;
  reference: string;
  accountId: string;
  score?: number;
  productCode: string;
  note: string;
  effectiveDate?: string;
  updatedAt: string;
}
