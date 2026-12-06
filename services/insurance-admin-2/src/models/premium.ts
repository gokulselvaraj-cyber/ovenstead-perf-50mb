export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Premium {
  id: string;
  approvedBy: string;
  effectiveDate: string;
  productCode?: string;
  dueDate: string;
  attempts: number;
  reasonCode?: string;
  updatedAt: string;
  status: string;
  region?: string;
  reference: string;
  note: string;
  channel?: string;
  score: number;
  term: number;
  customerId?: string;
  expiryDate: string;
  active: boolean;
  priority?: number;
  ratePercent: number;
  riskBand: string;
  externalId?: string;
  accountId: string;
  branchCode: string;
  createdAt?: string;
  currency: string;
  feeAmount: number;
  limitAmount?: number;
  amount: number;
}
