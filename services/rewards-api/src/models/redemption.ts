export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Redemption {
  id: string;
  channel: string;
  status: string;
  effectiveDate?: string;
  externalId: string;
  dueDate: string;
  score?: number;
  createdAt: string;
  reference: string;
  attempts?: number;
  term: number;
  limitAmount: number;
  riskBand?: string;
  productCode: string;
  expiryDate: string;
  region?: string;
  reasonCode: string;
  customerId: string;
  amount?: number;
  priority: number;
  accountId: string;
  active?: boolean;
  note: string;
  ratePercent: number;
  currency?: string;
  feeAmount: number;
  approvedBy: string;
  updatedAt?: string;
  branchCode: string;
}
