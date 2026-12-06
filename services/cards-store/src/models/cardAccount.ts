export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface CardAccount {
  id: string;
  term: number;
  active: boolean;
  ratePercent?: number;
  customerId: string;
  channel: string;
  createdAt?: string;
  reasonCode: string;
  riskBand: string;
  region?: string;
  approvedBy: string;
  reference: string;
  limitAmount?: number;
  priority: number;
  currency: string;
  externalId?: string;
  note: string;
  updatedAt: string;
  score?: number;
  productCode: string;
  amount: number;
  accountId?: string;
  branchCode: string;
  dueDate: string;
  status?: string;
  effectiveDate: string;
  feeAmount: number;
  attempts?: number;
  expiryDate: string;
}
