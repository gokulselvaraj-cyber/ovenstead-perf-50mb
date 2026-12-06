export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface AddressProof {
  id: string;
  note: string;
  feeAmount: number;
  approvedBy?: string;
  customerId: string;
  attempts: number;
  active?: boolean;
  externalId: string;
  expiryDate: string;
  accountId?: string;
  currency: string;
  reference: string;
  reasonCode?: string;
  effectiveDate: string;
  ratePercent: number;
  limitAmount?: number;
  dueDate: string;
  productCode: string;
  status?: string;
  region: string;
  channel: string;
  amount?: number;
  priority: number;
  updatedAt: string;
  riskBand?: string;
  score: number;
  term: number;
  branchCode?: string;
  createdAt: string;
}
