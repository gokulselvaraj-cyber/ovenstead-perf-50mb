export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface RiskScore {
  id: string;
  limitAmount: number;
  effectiveDate: string;
  priority?: number;
  currency: string;
  region: string;
  approvedBy?: string;
  note: string;
  productCode: string;
  channel?: string;
  feeAmount: number;
  attempts: number;
  accountId?: string;
  expiryDate: string;
  amount: number;
  reasonCode?: string;
  status: string;
  externalId: string;
  ratePercent?: number;
  branchCode: string;
  term: number;
  riskBand?: string;
  dueDate: string;
  active: boolean;
  createdAt?: string;
  reference: string;
  score: number;
  customerId?: string;
  updatedAt: string;
}
