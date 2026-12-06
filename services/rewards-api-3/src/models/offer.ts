export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Offer {
  id: string;
  ratePercent: number;
  dueDate: string;
  approvedBy?: string;
  feeAmount: number;
  externalId: string;
  currency?: string;
  effectiveDate: string;
  expiryDate: string;
  active?: boolean;
  score: number;
  reference: string;
  updatedAt?: string;
  reasonCode: string;
  riskBand: string;
  region?: string;
  priority: number;
  attempts: number;
  createdAt?: string;
  term: number;
  amount: number;
  note?: string;
  customerId: string;
  productCode: string;
  limitAmount?: number;
  status: string;
  channel: string;
  branchCode?: string;
  accountId: string;
}
