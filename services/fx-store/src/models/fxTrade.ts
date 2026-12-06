export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface FxTrade {
  id: string;
  channel: string;
  term: number;
  feeAmount?: number;
  reasonCode: string;
  limitAmount: number;
  branchCode?: string;
  dueDate: string;
  productCode: string;
  riskBand?: string;
  accountId: string;
  amount: number;
  active?: boolean;
  score: number;
  reference: string;
  externalId?: string;
  status: string;
  currency: string;
  priority?: number;
  ratePercent: number;
  updatedAt: string;
  attempts?: number;
  region: string;
  expiryDate: string;
  createdAt?: string;
  effectiveDate: string;
  approvedBy: string;
  note?: string;
  customerId: string;
}
