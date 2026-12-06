export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Evidence {
  id: string;
  reasonCode: string;
  dueDate: string;
  note?: string;
  amount: number;
  createdAt: string;
  priority?: number;
  limitAmount: number;
  reference: string;
  ratePercent?: number;
  attempts: number;
  externalId: string;
  channel?: string;
  approvedBy: string;
  branchCode: string;
  expiryDate?: string;
  score: number;
  updatedAt: string;
  region?: string;
  currency: string;
  effectiveDate: string;
  riskBand?: string;
  accountId: string;
  term: number;
  productCode?: string;
  active: boolean;
  status: string;
  customerId?: string;
  feeAmount: number;
}
