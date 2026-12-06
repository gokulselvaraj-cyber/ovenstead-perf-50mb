export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Redemption {
  id: string;
  branchCode: string;
  currency: string;
  reference?: string;
  createdAt: string;
  feeAmount: number;
  updatedAt?: string;
  region: string;
  expiryDate: string;
  note?: string;
  status: string;
  limitAmount: number;
  riskBand?: string;
  channel: string;
  customerId: string;
  externalId?: string;
  term: number;
  accountId: string;
  ratePercent?: number;
  score: number;
  active: boolean;
  amount?: number;
  approvedBy: string;
  dueDate: string;
  priority?: number;
  attempts: number;
  reasonCode: string;
  effectiveDate?: string;
  productCode: string;
}
