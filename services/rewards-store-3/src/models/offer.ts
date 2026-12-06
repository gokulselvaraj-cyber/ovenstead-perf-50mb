export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Offer {
  id: string;
  amount: number;
  note: string;
  reasonCode?: string;
  region: string;
  term: number;
  externalId?: string;
  riskBand: string;
  attempts: number;
  branchCode?: string;
  dueDate: string;
  priority: number;
  expiryDate?: string;
  active: boolean;
  score: number;
  approvedBy?: string;
  currency: string;
  accountId: string;
  limitAmount?: number;
  effectiveDate: string;
  status: string;
  feeAmount?: number;
  customerId: string;
  reference: string;
  ratePercent?: number;
  channel: string;
  createdAt: string;
  updatedAt?: string;
  productCode: string;
}
